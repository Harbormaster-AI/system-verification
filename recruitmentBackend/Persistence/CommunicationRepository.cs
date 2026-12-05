
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class CommunicationRepository : ICommunicationRepository
{
    private readonly ApplicationDbContext _db;

    public CommunicationRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Communication?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Communications
            .Include(x => x.Application)
            .Include(x => x.SenderRecruiter)
            .Include(x => x.RecipientCandidate)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Communication>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Communications
            .AsNoTracking()
            .Include(x => x.Application)
            .Include(x => x.SenderRecruiter)
            .Include(x => x.RecipientCandidate)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Communication communication, CancellationToken cancellationToken)
    {
        _db.Communications.Add(communication);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Communication communication, CancellationToken cancellationToken)
    {
        _db.Communications.Update(communication);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Communication communication, CancellationToken cancellationToken)
    {
        _db.Communications.Remove(communication);
        await _db.SaveChangesAsync(cancellationToken);
    }

}
