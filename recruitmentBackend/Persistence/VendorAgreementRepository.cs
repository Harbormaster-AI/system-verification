
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class VendorAgreementRepository : IVendorAgreementRepository
{
    private readonly ApplicationDbContext _db;

    public VendorAgreementRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<VendorAgreement?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.VendorAgreements
            .Include(x => x.Organization)
            .Include(x => x.Agency)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<VendorAgreement>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.VendorAgreements
            .AsNoTracking()
            .Include(x => x.Organization)
            .Include(x => x.Agency)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(VendorAgreement vendorAgreement, CancellationToken cancellationToken)
    {
        _db.VendorAgreements.Add(vendorAgreement);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(VendorAgreement vendorAgreement, CancellationToken cancellationToken)
    {
        _db.VendorAgreements.Update(vendorAgreement);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(VendorAgreement vendorAgreement, CancellationToken cancellationToken)
    {
        _db.VendorAgreements.Remove(vendorAgreement);
        await _db.SaveChangesAsync(cancellationToken);
    }

}
