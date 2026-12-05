
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class ApplicationStageHistoryRepository : IApplicationStageHistoryRepository
{
    private readonly ApplicationDbContext _db;

    public ApplicationStageHistoryRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<ApplicationStageHistory?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.ApplicationStageHistorys
            .Include(x => x.Application)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<ApplicationStageHistory>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.ApplicationStageHistorys
            .AsNoTracking()
            .Include(x => x.Application)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(ApplicationStageHistory applicationStageHistory, CancellationToken cancellationToken)
    {
        _db.ApplicationStageHistorys.Add(applicationStageHistory);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(ApplicationStageHistory applicationStageHistory, CancellationToken cancellationToken)
    {
        _db.ApplicationStageHistorys.Update(applicationStageHistory);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(ApplicationStageHistory applicationStageHistory, CancellationToken cancellationToken)
    {
        _db.ApplicationStageHistorys.Remove(applicationStageHistory);
        await _db.SaveChangesAsync(cancellationToken);
    }

}
